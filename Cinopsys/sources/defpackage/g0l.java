package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class g0l {
    public final sdl a;
    public final euk b;
    public final Context c;

    public g0l(sdl sdlVar, euk eukVar, Context context) {
        new Handler(Looper.getMainLooper());
        this.a = sdlVar;
        this.b = eukVar;
        this.c = context;
    }

    public static void b(ec0 ec0Var, zg zgVar, rfl rflVar) {
        if (ec0Var == null || zgVar == null || !ec0Var.d(rflVar) || ec0Var.i()) {
            return;
        }
        ec0Var.h();
        zgVar.P(new d85(ec0Var.g(rflVar).getIntentSender()).c(), null);
    }

    public final nfl a() {
        String packageName = this.c.getPackageName();
        sdl sdlVar = this.a;
        sfl sflVar = sdlVar.a;
        if (sflVar != null) {
            sdl.e.f("requestUpdateInfo(%s)", packageName);
            jyg jygVar = new jyg();
            sflVar.a().post(new q9l(sflVar, jygVar, jygVar, new q9l(jygVar, jygVar, packageName, sdlVar)));
            return jygVar.a;
        }
        mu5 mu5Var = sdl.e;
        Object[] objArr = {-9};
        mu5Var.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", mu5.g(mu5Var.b, "onError(%d)", objArr));
        }
        return leg.k0(new g37(-9));
    }
}
