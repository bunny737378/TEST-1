package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class b36 {
    public final Context a;
    public final String b;
    public final pe8 c;
    public final e50 d;
    public final i60 e;
    public final Looper f;
    public final int g;
    public final zhk h;
    public final xe8 i;
    public final h36 j;

    public b36(Context context, pe8 pe8Var, e50 e50Var, a36 a36Var) {
        ual.q("Null context is not permitted.", context);
        ual.q("Api must not be null.", pe8Var);
        ual.q("Settings must not be null; use Settings.DEFAULT_SETTINGS instead.", a36Var);
        Context applicationContext = context.getApplicationContext();
        ual.q("The provided context did not have an application context.", applicationContext);
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = pe8Var;
        this.d = e50Var;
        this.f = a36Var.b;
        this.e = new i60(pe8Var, e50Var, attributionTag);
        this.h = new zhk(this);
        h36 h36VarE = h36.e(applicationContext);
        this.j = h36VarE;
        this.g = h36VarE.z.getAndIncrement();
        this.i = a36Var.a;
        cjk cjkVar = h36VarE.E;
        cjkVar.sendMessage(cjkVar.obtainMessage(7, this));
    }

    public final ai2 a() {
        ai2 ai2Var = new ai2((byte) 12, false);
        Set set = Collections.EMPTY_SET;
        xe0 xe0Var = (xe0) ai2Var.t;
        if (xe0Var == null) {
            xe0Var = new xe0(0);
            ai2Var.t = xe0Var;
        }
        xe0Var.addAll(set);
        Context context = this.a;
        ai2Var.v = context.getClass().getName();
        ai2Var.u = context.getPackageName();
        return ai2Var;
    }

    public final nfl b(int i, iyg iygVar) {
        dik dikVarA;
        jyg jygVar = new jyg();
        h36 h36Var = this.j;
        h36Var.getClass();
        cjk cjkVar = h36Var.E;
        short s = iygVar.c;
        nfl nflVar = jygVar.a;
        if (s != 0 && (dikVarA = dik.a(h36Var, s, this.e)) != null) {
            cjkVar.getClass();
            g76 g76Var = new g76(cjkVar, (byte) 2);
            nflVar.getClass();
            nflVar.b.c(new x1l(g76Var, dikVarA));
            nflVar.p();
        }
        cjkVar.sendMessage(cjkVar.obtainMessage(4, new fik(new qik(i, iygVar, jygVar, this.i), h36Var.A.get(), this)));
        return nflVar;
    }
}
