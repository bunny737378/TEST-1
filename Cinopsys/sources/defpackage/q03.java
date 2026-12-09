package defpackage;

import android.os.CancellationSignal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q03 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q03(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p4g) obj).l(null);
                break;
            case 1:
                z2h z2hVar = (z2h) obj;
                if (z2hVar != null) {
                    eq7 eq7Var = z2hVar.d;
                    if (eq7Var != null) {
                        eq7Var.f(h5h.b);
                    }
                    eq7 eq7Var2 = z2hVar.d;
                    if (eq7Var2 != null) {
                        eq7Var2.g(h5h.b);
                    }
                }
                break;
            default:
                egi egiVar = (egi) obj;
                y3h y3hVar = egiVar.a;
                uq3 uq3Var = egiVar.b;
                y3hVar.b.a().r();
                q0h q0hVar = y3hVar.b;
                q0hVar.B = null;
                egiVar.o(q0hVar);
                y3hVar.b(uq3Var, true, l1h.q);
                y3hVar.f(true);
                y3hVar.e(y3hVar.b.w);
                break;
        }
    }
}
