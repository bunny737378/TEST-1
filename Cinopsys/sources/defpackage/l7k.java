package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.cinopsys.movieshows.R;
import java.util.HashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class l7k {
    public static final j7k k = new j7k();
    public final Context a;
    public final k8k b;
    public final int c;
    public final wv0 d;
    public final ym2 e;
    public final f8k f;
    public final ea0 g;
    public final li3 h;
    public final int i;
    public final int j;

    public l7k(Context context, k8k k8kVar, int i, wv0 wv0Var, ym2 ym2Var, f8k f8kVar, ea0 ea0Var, li3 li3Var) {
        context.getClass();
        k8kVar.getClass();
        wv0Var.getClass();
        ym2Var.getClass();
        f8kVar.getClass();
        ea0Var.getClass();
        li3Var.getClass();
        this.a = context;
        this.b = k8kVar;
        this.c = i;
        this.d = wv0Var;
        this.e = ym2Var;
        this.f = f8kVar;
        this.g = ea0Var;
        this.h = li3Var;
        this.i = context.getResources().getDimensionPixelSize(R.dimen.widget_poster_width);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.widget_poster_height);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(wh9 wh9Var, Integer num, String str, String str2, int i, int i2, la3 la3Var) {
        k7k k7kVar;
        if (la3Var instanceof k7k) {
            k7kVar = (k7k) la3Var;
            int i3 = k7kVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                k7kVar.x = i3 - Integer.MIN_VALUE;
            } else {
                k7kVar = new k7k(this, la3Var);
            }
        } else {
            k7kVar = new k7k(this, la3Var);
        }
        Object objW = k7kVar.v;
        int i4 = k7kVar.x;
        ja3 ja3Var = null;
        try {
            if (i4 == 0) {
                d26.N(objW);
                li3 li3Var = this.h;
                HashMap map = li3Var.a;
                wh9Var.getClass();
                if (num != null && (wh9Var == wh9.t || wh9Var == wh9.u)) {
                    String str3 = wh9Var.name() + ":" + num + ":" + ul8.x(li3Var.b, str);
                    String str4 = wh9Var.name() + ":" + num + ":";
                    String str5 = (String) map.get(str3);
                    if (str5 == null) {
                        str5 = (String) map.get(str4);
                    }
                    if (str5 != null) {
                        if (str5.length() <= 0) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            str2 = str5;
                        }
                    }
                }
                if (str2 != null) {
                    hv6 hv6Var = new hv6(this.a);
                    hv6Var.c = str2;
                    hv6Var.c(s06.c(i, i2));
                    Bitmap.Config config = Bitmap.Config.RGB_565;
                    w25 w25Var = ov6.a;
                    hv6Var.b().a(ov6.b, config);
                    l7j l7jVar = new l7j((byte) 2, ja3Var, this, hv6Var.a());
                    k7kVar.x = 1;
                    objW = bv3.W(5000L, l7jVar, k7kVar);
                    jc3 jc3Var = jc3.q;
                    if (objW == jc3Var) {
                        return jc3Var;
                    }
                }
                return null;
            }
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objW);
            return (Bitmap) objW;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }
}
