package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class xs3 implements id7 {
    public static final xs3 b = new xs3(0);
    public static final xs3 c = new xs3(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ xs3(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        switch (this.a) {
            case 0:
                return new Date(jv3Var.w());
            default:
                Date dateD = b97.d(jv3Var.u());
                dateD.getClass();
                return dateD;
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        switch (this.a) {
            case 0:
                Date date = (Date) obj;
                date.getClass();
                yp4Var.A(date.getTime());
                break;
            default:
                Date date2 = (Date) obj;
                date2.getClass();
                yp4Var.D(b97.b(date2));
                break;
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        switch (this.a) {
            case 0:
                return zsk.e("Date", zqb.K);
            default:
                return zsk.e("ISO8601Date", zqb.M);
        }
    }
}
