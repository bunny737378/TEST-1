package defpackage;

import j$.time.LocalTime;
import j$.time.format.DateTimeParseException;

/* JADX INFO: loaded from: classes3.dex */
public final class fd8 implements id7 {
    public static final fd8 a = new fd8();
    public static final crb b = zsk.e("kotlinx.datetime.LocalTime", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        ad8 ad8Var = bd8.Companion;
        String strU = jv3Var.u();
        cvg cvgVar = ed8.a;
        dd8 dd8Var = (dd8) cvgVar.getValue();
        ad8Var.getClass();
        strU.getClass();
        dd8Var.getClass();
        if (dd8Var != ((dd8) cvgVar.getValue())) {
            return (bd8) dd8Var.c(strU);
        }
        try {
            return new bd8(LocalTime.parse(strU));
        } catch (DateTimeParseException e) {
            throw new pt3((Throwable) e);
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bd8 bd8Var = (bd8) obj;
        bd8Var.getClass();
        yp4Var.D(bd8Var.toString());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
