package io.github.gloriagem91081_arch.gesturefull;
import android.view.View;
import android.view.WindowManager;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
public class Main implements IXposedHookLoadPackage {
  public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lp) {
    XposedBridge.log("GestureFull load " + lp.packageName);
    if (!"com.miui.home".equals(lp.packageName)) return;
    Class<?> cls = XposedHelpers.findClass("com.miui.home.recents.GestureStubView", lp.classLoader);
    XposedHelpers.findAndHookMethod(cls, "getGestureStubWindowParam", new XC_MethodHook() {
      protected void afterHookedMethod(MethodHookParam p) {
        try {
          WindowManager.LayoutParams lp2 = (WindowManager.LayoutParams) p.getResult();
          if (lp2 == null) return;
          XposedBridge.log("GestureFull param title=" + lp2.getTitle() + " w=" + lp2.width + " h=" + lp2.height);
          if (lp2.width >= lp2.height) return;
          View v = (View) p.thisObject;
          android.util.DisplayMetrics dm = new android.util.DisplayMetrics(); ((android.view.WindowManager) v.getContext().getSystemService(android.content.Context.WINDOW_SERVICE)).getDefaultDisplay().getRealMetrics(dm); int h = dm.heightPixels;
          lp2.height = h;
          lp2.verticalMargin = 0f;
          lp2.y = 0;
        } catch (Throwable e) { XposedBridge.log("GestureFull err " + e); }
      }
    });
  }
}
