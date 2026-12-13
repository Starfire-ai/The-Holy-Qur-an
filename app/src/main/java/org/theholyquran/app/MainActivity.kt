>Unit){
 val ctx=LocalContext.current
 var count by remember(doc){mutableIntStateOf(0)}
 var error by remember(doc){mutableStateOf<String?>(null)}
 val startPage=(initialPage ?: lastPage).coerceAtLeast(0)
 val listState= rememberLazyListState(initialFirstVisibleItemIndex=startPage)
 LaunchedEffect(doc){
  try {
   count=withContext(Dispatchers.IO){
    val f=File(ctx.cacheDir,doc.asset.substringAfterLast('/'))
    if(!f.exists())ctx.assets.open(doc.asset).use{a->f.outputStream().use{a.copyTo(it)}}
    PdfRenderer(ParcelFileDescriptor.open(f,ParcelFileDescriptor.MODE_READ_ONLY)).use{it.pageCount}
   }
  }catch(e:Exception){error=e.message ?: "Unable to open this offline edition."}
 }
 LaunchedEffect(doc,count,listState){
  snapshotFlow{listState.firstVisibleItemIndex}.collect{visiblePage->if(count>0)savePage(visiblePage)}
 }
 Scaffold(topBar={TopAppBar(title={Text(doc.title,maxLines=1)},navigationIcon={IconButton(onClick=back){Icon(Icons.Default.ArrowBack,"Back")}})}){padding->
  if(count>0){
   LazyColumn(
    state=listState,
    modifier=Modifier.fillMaxSize().padding(padding),
    contentPadding=PaddingValues(bottom=18.dp),
    verticalArrangement=Arrangement.spacedBy(8.dp)
   ){
    items(count){index->PdfPage(doc=doc,pageIndex=index)}
   }
  }else Box(Modifier.fillMaxSize().padding(padding),contentAlignment=Alignment.Center){Text(error ?: "Opening offline edition…",color=if(error==null)Color.Gray else MaterialTheme.colorScheme.error)}
 }
}

@Composable private fun PdfPage(doc:Edition,pageIndex:Int){
 val ctx=LocalContext.current
 var bitmap by remember(doc,pageIndex){mutableStateOf<Bitmap?>(null)}
 var zoom by remember(doc,pageIndex){mutableFloatStateOf(1f)}
 var pan by remember(doc,pageIndex){mutableStateOf(Offset.Zero)}
 LaunchedEffect(doc,pageIndex){
  bitmap=withContext(Dispatchers.IO){
   val file=File(ctx.cacheDir,doc.asset.substringAfterLast('/'))
   if(!file.exists())ctx.assets.open(doc.asset).use{input->file.outputStream().use{input.copyTo(it)}}
   PdfRenderer(ParcelFileDescriptor.open(file,ParcelFileDescriptor.MODE_READ_ONLY)).use{renderer->
    if(pageIndex !in 0 until renderer.pageCount) null else renderer.openPage(pageIndex).use{page->
     val width=1200
     val height=(width.toFloat()*page.height/page.width).toInt().coerceAtLeast(1)
     Bitmap.createBitmap(width,height,Bitmap.Config.ARGB_8888).also{page.render(it,null,null,PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)}
    }
   }
  }
 }
 if(bitmap!=null){
  Image(
   bitmap!!.asImageBitmap(),null,
   Modifier.fillMaxWidth()
    .pointerInput(doc,pageIndex){detectTransformGestures{_,gesturePan,gestureZoom,_->
     zoom=(zoom*gestureZoom).coerceIn(1f,4f)
     pan=if(zoom==1f)Offset.Zero else pan+gesturePan
    }}
    .graphicsLayer(scaleX=zoom,scaleY=zoom,translationX=pan.x,translationY=pan.y),
   contentScale=androidx.compose.ui.layout.ContentScale.FillWidth
  )
 }else Box(Modifier.fillMaxWidth().height(240.dp),contentAlignment=Alignment.Center){CircularProgressIndicator()}
}
