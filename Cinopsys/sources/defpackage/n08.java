package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n08 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ n08(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return new wj2();
            case 1:
                return new le0(o48.a);
            case 2:
                return new le0(o48.a);
            case 3:
                return new le0(o58.a);
            case 4:
                return new le0(k38.a);
            case 5:
                return new le0(c58.a);
            case 6:
                return new le0(o48.a);
            case 7:
                return new le0(o48.a);
            case 8:
                return new le0(o58.a);
            case 9:
                return new le0(k38.a);
            case 10:
                return new le0(c58.a);
            case 11:
                return woiVar;
            case 12:
                return Boolean.TRUE;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return lj0.a;
            case 14:
                return new ae3();
            case 15:
                return new ae3();
            case 16:
                return new hx5();
            case 17:
                return new hx5();
            case 18:
                fa8 fa8Var = new fa8(new vc0((byte) 0));
                nt3.i(fa8Var);
                sy1.B(fa8Var, '-');
                nt3.k(fa8Var);
                sy1.B(fa8Var, '-');
                jt3.q(fa8Var);
                return new ga8(fa8Var.build());
            case 19:
                fa8 fa8Var2 = new fa8(new vc0((byte) 0));
                nt3.i(fa8Var2);
                nt3.k(fa8Var2);
                jt3.q(fa8Var2);
                return new ga8(fa8Var2.build());
            case 20:
                pa8 pa8Var = new pa8(new vc0((byte) 0));
                pa8Var.f((s0) ha8.a.getValue());
                sy1.u(pa8Var, new gt5[]{new rw7((byte) 23)}, new rw7((byte) 24));
                dd8 dd8Var = (dd8) ed8.a.getValue();
                dd8Var.getClass();
                pa8Var.n(dd8Var.a);
                return new qa8(pa8Var.build());
            case 21:
            case 22:
                return null;
            case 23:
                return woiVar;
            case 24:
                return new le0(s9e.a);
            case 25:
                cd8 cd8Var = new cd8(new vc0((byte) 0));
                lt3.l(cd8Var);
                sy1.B(cd8Var, ':');
                lt3.t(cd8Var);
                sy1.u(cd8Var, new gt5[]{new rw7((byte) 25)}, new rw7((byte) 26));
                return new dd8(cd8Var.build());
            case 26:
                qjc[] qjcVarArrValues = qjc.values();
                qjcVarArrValues.getClass();
                return new xs4("com.revenuecat.purchases.PurchasesAreCompletedBy", (Enum[]) qjcVarArrValues);
            case 27:
                int i = MainActivity.M0;
                return tl8.B(null);
            case 28:
                return new xs4("com.revenuecat.purchases.paywalls.components.properties.MaskShape.Circle", zk8.INSTANCE, new Annotation[0]);
            default:
                return new xs4("com.revenuecat.purchases.paywalls.components.properties.MaskShape.Concave", bl8.INSTANCE, new Annotation[0]);
        }
    }
}
