package com.nexora.os
import android.app.Activity
import android.app.AppOpsManager
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.webkit.*
import org.json.JSONArray
import org.json.JSONObject
import java.util.Calendar
class MainActivity:Activity(){
 private lateinit var web:WebView
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);web=WebView(this);web.settings.javaScriptEnabled=true;web.settings.domStorageEnabled=true;web.settings.allowFileAccess=true;web.webViewClient=WebViewClient();web.webChromeClient=WebChromeClient();web.addJavascriptInterface(Bridge(this),"NexoraAndroid");setContentView(web);web.loadUrl("file:///android_asset/index.html")}
 @Deprecated("Deprecated in Java") override fun onBackPressed(){if(web.canGoBack())web.goBack() else super.onBackPressed()}
}
class Bridge(private val c:Context){
 private fun allowed():Boolean{val a=c.getSystemService(Context.APP_OPS_SERVICE) as AppOpsManager
 @Suppress("DEPRECATION") return a.checkOpNoThrow("android:get_usage_stats",android.os.Process.myUid(),c.packageName)==AppOpsManager.MODE_ALLOWED}
 @JavascriptInterface fun openUsageSettings(){c.startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))}
 @JavascriptInterface fun getUsageStats():String{val out=JSONObject();val arr=JSONArray();if(!allowed()){out.put("permission",false);out.put("apps",arr);out.put("totalMs",0);return out.toString()}
 val cal=Calendar.getInstance();cal.set(Calendar.HOUR_OF_DAY,0);cal.set(Calendar.MINUTE,0);cal.set(Calendar.SECOND,0);cal.set(Calendar.MILLISECOND,0)
 val mgr=c.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
 val rows=mgr.queryUsageStats(UsageStatsManager.INTERVAL_DAILY,cal.timeInMillis,System.currentTimeMillis()).filter{it.totalTimeInForeground>0&&it.packageName!=c.packageName}.sortedByDescending{it.totalTimeInForeground}
 var total=0L;for(row in rows.take(20)){total+=row.totalTimeInForeground;val label=try{val ai=c.packageManager.getApplicationInfo(row.packageName,0);c.packageManager.getApplicationLabel(ai).toString()}catch(e:Exception){row.packageName};arr.put(JSONObject().put("label",label).put("timeMs",row.totalTimeInForeground))}
 out.put("permission",true);out.put("apps",arr);out.put("totalMs",total);return out.toString()}
}
