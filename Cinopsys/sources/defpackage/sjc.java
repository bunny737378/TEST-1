package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class sjc {
    public final Context a;
    public final String b;
    public final String c;
    public final qjc d;
    public final ExecutorService e;
    public final kag f;
    public final jn3 g;
    public final gs4 h;
    public final mu5 i;

    public sjc(tq0 tq0Var) {
        Context applicationContext = (Context) tq0Var.a;
        if (!applicationContext.isDeviceProtectedStorage()) {
            applicationContext = applicationContext.getApplicationContext();
            applicationContext.getClass();
        }
        this.a = applicationContext;
        this.b = xcg.y1((String) tq0Var.g).toString();
        this.c = (String) tq0Var.b;
        this.d = (qjc) tq0Var.c;
        this.e = (ExecutorService) tq0Var.d;
        this.f = (kag) tq0Var.e;
        this.h = (gs4) tq0Var.f;
        this.g = (jn3) tq0Var.h;
        this.i = (mu5) tq0Var.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!sjc.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        sjc sjcVar = (sjc) obj;
        return e77.i(this.b, sjcVar.b) && e77.i(this.c, sjcVar.c) && this.d == sjcVar.d && this.f == sjcVar.f && this.g.equals(sjcVar.g) && this.h == sjcVar.h && e77.i(this.i, sjcVar.i);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.c;
        return ((this.i.hashCode() + ((((((this.h.hashCode() + ((this.g.hashCode() + ((((this.f.hashCode() + ((((this.d.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31) + 1231) * 31)) * 31) + 1237) * 31)) * 31)) * 31) + 1237) * 31) + 1231) * 961)) * 31) + 1237;
    }
}
