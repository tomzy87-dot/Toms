package pl.tomsbud.pro;
import android.content.Context;
import android.print.PrintManager;
import android.print.PrintAttributes;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
@CapacitorPlugin(name="OfferPrinter")
public class OfferPrinter extends Plugin {
private WebView view;
@PluginMethod public void print(PluginCall call){String html=call.getString("html");if(html==null){call.reject("Brak oferty");return;}getActivity().runOnUiThread(()->{view=new WebView(getActivity());view.setWebViewClient(new WebViewClient(){@Override public void onPageFinished(WebView v,String url){PrintManager pm=(PrintManager)getActivity().getSystemService(Context.PRINT_SERVICE);pm.print("Oferta TOMS-BUD",v.createPrintDocumentAdapter("Oferta TOMS-BUD"),new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).build());call.resolve();}});view.loadDataWithBaseURL(null,html,"text/html","UTF-8",null);});}
}