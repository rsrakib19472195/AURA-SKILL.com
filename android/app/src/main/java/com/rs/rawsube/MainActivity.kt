package com.rs.rawsube
import android.net.Uri
import android.os.Bundle
import android.webkit.*
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
class MainActivity:ComponentActivity(){
 private var callback:ValueCallback<Array<Uri>>?=null
 private val picker=registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.GetContent()){u->callback?.onReceiveValue(if(u!=null) arrayOf(u) else null);callback=null}
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{
  var w by remember{mutableStateOf<WebView?>(null)}
  BackHandler(w?.canGoBack()==true){w?.goBack()}
  AndroidView(Modifier.fillMaxSize(),factory={ctx->WebView(ctx).apply{
   w=this;settings.javaScriptEnabled=true;settings.domStorageEnabled=true;settings.mediaPlaybackRequiresUserGesture=false
   webViewClient=WebViewClient()
   webChromeClient=object:WebChromeClient(){override fun onShowFileChooser(v:WebView?,f:ValueCallback<Array<Uri>>?,p:FileChooserParams?):Boolean{callback?.onReceiveValue(null);callback=f;picker.launch("video/*");return true}}
   loadUrl("file:///android_asset/index.html")
  }},update={w=it})
 }}
 override fun onDestroy(){callback?.onReceiveValue(null);super.onDestroy()}
}