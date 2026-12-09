package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class co5 implements id7 {
    public static final co5 a = new co5();
    public static final crb b = zsk.e("FontSize", zqb.J);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            throw new o9e("Expected font_size to be part of a JSON object");
        }
        wa7 wa7VarM = tmbVar.m();
        zb7 zb7Var = wa7VarM instanceof zb7 ? (zb7) wa7VarM : null;
        if (zb7Var == null) {
            throw new o9e("Expected font_size to be a JsonPrimitive");
        }
        if (zb7Var.f()) {
            String strD = zb7Var.d();
            switch (strD.hashCode()) {
                case -1383701233:
                    if (strD.equals("body_l")) {
                        i = 17;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case -1383701232:
                    if (strD.equals("body_m")) {
                        i = 15;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case -1383701226:
                    if (strD.equals("body_s")) {
                        i = 13;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case -209710737:
                    if (strD.equals("heading_l")) {
                        i = 28;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case -209710736:
                    if (strD.equals("heading_m")) {
                        i = 24;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case -209710730:
                    if (strD.equals("heading_s")) {
                        i = 20;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case 54935217:
                    if (strD.equals("body_xl")) {
                        i = 18;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case 331460015:
                    if (strD.equals("heading_xxl")) {
                        i = 40;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case 2088902225:
                    if (strD.equals("heading_xl")) {
                        i = 34;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                case 2088902232:
                    if (strD.equals("heading_xs")) {
                        i = 16;
                        break;
                    }
                    throw new o9e("Unknown font size name: ".concat(strD));
                default:
                    throw new o9e("Unknown font size name: ".concat(strD));
            }
        }
        try {
            long jI = xa7.i(zb7Var);
            if (-2147483648L > jI || jI > 2147483647L) {
                throw new NumberFormatException(zb7Var.d() + " is not an Int");
            }
            i = (int) jI;
        } catch (ua7 e) {
            throw new NumberFormatException(e.q);
        }
        return Integer.valueOf(i);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Number) obj).intValue();
        throw new IllegalStateException("Serialization is not implemented as it is not (yet) needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
