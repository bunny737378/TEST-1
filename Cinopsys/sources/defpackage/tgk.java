package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class tgk {
    public final f9j a;
    public final Handler b = new Handler(Looper.getMainLooper());

    public tgk(f9j f9jVar) {
        this.a = f9jVar;
    }

    @JavascriptInterface
    public final boolean sendApiChange() {
        return this.b.post(new sgk(this, (byte) 4));
    }

    @JavascriptInterface
    public final void sendError(String str) {
        wkb wkbVar;
        str.getClass();
        if (str.equalsIgnoreCase("2")) {
            wkbVar = wkb.t;
        } else if (str.equalsIgnoreCase("5")) {
            wkbVar = wkb.u;
        } else if (str.equalsIgnoreCase("100")) {
            wkbVar = wkb.v;
        } else {
            boolean zEqualsIgnoreCase = str.equalsIgnoreCase("101");
            wkb wkbVar2 = wkb.w;
            if (zEqualsIgnoreCase || str.equalsIgnoreCase("150")) {
                wkbVar = wkbVar2;
            } else {
                wkbVar = str.equalsIgnoreCase("153") ? wkb.x : wkb.q;
            }
        }
        this.b.post(new yt(this, wkbVar, (byte) 13));
    }

    @JavascriptInterface
    public final void sendPlaybackQualityChange(String str) {
        ukb ukbVar;
        str.getClass();
        if (str.equalsIgnoreCase("small")) {
            ukbVar = ukb.t;
        } else if (str.equalsIgnoreCase("medium")) {
            ukbVar = ukb.u;
        } else if (str.equalsIgnoreCase("large")) {
            ukbVar = ukb.v;
        } else if (str.equalsIgnoreCase("hd720")) {
            ukbVar = ukb.w;
        } else if (str.equalsIgnoreCase("hd1080")) {
            ukbVar = ukb.x;
        } else if (str.equalsIgnoreCase("highres")) {
            ukbVar = ukb.y;
        } else {
            ukbVar = str.equalsIgnoreCase("default") ? ukb.z : ukb.q;
        }
        this.b.post(new sgk(this, (Enum) ukbVar, (byte) 1));
    }

    @JavascriptInterface
    public final void sendPlaybackRateChange(String str) {
        vkb vkbVar;
        str.getClass();
        if (str.equalsIgnoreCase("0.25")) {
            vkbVar = vkb.t;
        } else if (str.equalsIgnoreCase("0.5")) {
            vkbVar = vkb.u;
        } else if (str.equalsIgnoreCase("0.75")) {
            vkbVar = vkb.v;
        } else if (str.equalsIgnoreCase("1")) {
            vkbVar = vkb.w;
        } else if (str.equalsIgnoreCase("1.25")) {
            vkbVar = vkb.x;
        } else if (str.equalsIgnoreCase("1.5")) {
            vkbVar = vkb.y;
        } else if (str.equalsIgnoreCase("1.75")) {
            vkbVar = vkb.z;
        } else {
            vkbVar = str.equalsIgnoreCase("2") ? vkb.A : vkb.q;
        }
        this.b.post(new sgk(this, (Enum) vkbVar, (byte) 3));
    }

    @JavascriptInterface
    public final boolean sendReady() {
        return this.b.post(new sgk(this, (byte) 5));
    }

    @JavascriptInterface
    public final void sendStateChange(String str) {
        xkb xkbVar;
        str.getClass();
        if (str.equalsIgnoreCase("UNSTARTED")) {
            xkbVar = xkb.t;
        } else if (str.equalsIgnoreCase("ENDED")) {
            xkbVar = xkb.u;
        } else if (str.equalsIgnoreCase("PLAYING")) {
            xkbVar = xkb.v;
        } else if (str.equalsIgnoreCase("PAUSED")) {
            xkbVar = xkb.w;
        } else if (str.equalsIgnoreCase("BUFFERING")) {
            xkbVar = xkb.x;
        } else {
            xkbVar = str.equalsIgnoreCase("CUED") ? xkb.y : xkb.q;
        }
        this.b.post(new yt(this, xkbVar, (byte) 14));
    }

    @JavascriptInterface
    public final void sendVideoCurrentTime(String str) {
        str.getClass();
        try {
            final float f = Float.parseFloat(str);
            this.b.post(new Runnable() { // from class: rgk
                @Override // java.lang.Runnable
                public final void run() {
                    f9j f9jVar = this.q.a;
                    Iterator<T> it = f9jVar.getListeners().iterator();
                    while (it.hasNext()) {
                        ((b4) it.next()).a(f9jVar.getInstance(), f);
                    }
                }
            });
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public final void sendVideoDuration(String str) {
        str.getClass();
        try {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            this.b.post(new sgk(this, Float.parseFloat(str), (byte) 2));
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendVideoId(String str) {
        str.getClass();
        return this.b.post(new yt(this, str, (byte) 12));
    }

    @JavascriptInterface
    public final void sendVideoLoadedFraction(String str) {
        str.getClass();
        try {
            this.b.post(new sgk(this, Float.parseFloat(str), (byte) 6));
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendYouTubeIFrameAPIReady() {
        return this.b.post(new sgk(this, (byte) 0));
    }
}
