package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ppb {
    public final String a;
    public final vgl b;
    public final gt5 c;
    public final hc3 d;
    public final Object e = new Object();
    public volatile opb f;

    public ppb(String str, vgl vglVar, gt5 gt5Var, hc3 hc3Var) {
        this.a = str;
        this.b = vglVar;
        this.c = gt5Var;
        this.d = hc3Var;
    }

    public final opb a(Object obj, hd7 hd7Var) {
        opb opbVar;
        Context context = (Context) obj;
        context.getClass();
        hd7Var.getClass();
        opb opbVar2 = this.f;
        if (opbVar2 != null) {
            return opbVar2;
        }
        synchronized (this.e) {
            if (this.f == null) {
                Context applicationContext = context.getApplicationContext();
                vgl vglVar = this.b;
                gt5 gt5Var = this.c;
                applicationContext.getClass();
                this.f = bf3.m(vglVar, (List) gt5Var.j(applicationContext), this.d, new f6a((Object) applicationContext, (Object) this, (byte) 3));
            }
            opbVar = this.f;
            opbVar.getClass();
        }
        return opbVar;
    }
}
