package defpackage;

import j$.time.YearMonth;
import j$.time.format.DateTimeParseException;

/* JADX INFO: loaded from: classes3.dex */
public final class ngk implements id7 {
    public static final ngk a = new ngk();
    public static final crb b = zsk.e("kotlinx.datetime.YearMonth", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        cgk cgkVar = dgk.Companion;
        String strU = jv3Var.u();
        cvg cvgVar = kgk.b;
        s0 s0Var = (s0) cvgVar.getValue();
        cgkVar.getClass();
        strU.getClass();
        s0Var.getClass();
        if (s0Var != ((s0) cvgVar.getValue())) {
            return (dgk) s0Var.c(strU);
        }
        try {
            String string = strU.toString();
            string.getClass();
            return new dgk(YearMonth.parse(qsh.F(3, string)));
        } catch (DateTimeParseException e) {
            throw new pt3((Throwable) e);
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dgk dgkVar = (dgk) obj;
        dgkVar.getClass();
        yp4Var.D(dgkVar.toString());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
