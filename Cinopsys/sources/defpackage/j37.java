package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public final class j37 {
    public final Context a;
    public final ef8 b;
    public final cvg c;
    public final n5g d;
    public final oyc e;

    public j37(Context context) {
        context.getClass();
        this.a = context;
        this.b = new ef8("InstallReferrerLink");
        this.c = new cvg(new ok5((Object) this, (byte) 8));
        n5g n5gVarA = o5g.a(null);
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
    }

    public final void a() {
        Object acdVar;
        Object acdVar2;
        cvg cvgVar = this.c;
        if (((SharedPreferences) cvgVar.getValue()).getBoolean("checked", false)) {
            this.d.j(((SharedPreferences) cvgVar.getValue()).getString("link", null));
            return;
        }
        try {
            Context context = this.a;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            acdVar = new i37(context);
            i37 i37Var = (i37) (acdVar instanceof acd ? null : acdVar);
            if (i37Var != null) {
                try {
                    i37Var.b(new oj8(this, i37Var, (byte) 14));
                    acdVar2 = woi.a;
                } catch (Throwable th) {
                    acdVar2 = new acd(th);
                }
                Throwable thA = dcd.a(acdVar2);
                if (thA != null) {
                    ef8 ef8Var = this.b;
                    ef8Var.getClass();
                    leg.X0(ef8Var.a, thA, "Install referrer service could not be reached", true);
                }
            }
        } catch (Throwable th2) {
            acdVar = new acd(th2);
        }
    }
}
