package defpackage;

import j$.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: classes3.dex */
public final class gvi implements id7 {
    public static final gvi a = new gvi();
    public static final crb b = zsk.e("kotlinx.datetime.UtcOffset", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        vui vuiVar = wui.Companion;
        String strU = jv3Var.u();
        cvg cvgVar = bvi.a;
        zui zuiVar = (zui) cvgVar.getValue();
        vuiVar.getClass();
        strU.getClass();
        zuiVar.getClass();
        if (zuiVar == ((zui) cvgVar.getValue())) {
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) dvi.a.getValue();
            dateTimeFormatter.getClass();
            return dvi.a(strU, dateTimeFormatter);
        }
        if (zuiVar == ((zui) bvi.b.getValue())) {
            DateTimeFormatter dateTimeFormatter2 = (DateTimeFormatter) dvi.b.getValue();
            dateTimeFormatter2.getClass();
            return dvi.a(strU, dateTimeFormatter2);
        }
        if (zuiVar != ((zui) bvi.c.getValue())) {
            return (wui) zuiVar.c(strU);
        }
        DateTimeFormatter dateTimeFormatter3 = (DateTimeFormatter) dvi.c.getValue();
        dateTimeFormatter3.getClass();
        return dvi.a(strU, dateTimeFormatter3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        wui wuiVar = (wui) obj;
        wuiVar.getClass();
        yp4Var.D(wuiVar.toString());
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
