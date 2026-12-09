package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iz2 implements au5 {
    @Override // defpackage.au5
    public final Object r(String str, Boolean bool, y93 y93Var, Object obj, Object obj2, uu5 uu5Var, Integer num) {
        int i;
        boolean zBooleanValue = bool.booleanValue();
        vt5 vt5Var = (vt5) obj;
        et5 et5Var = (et5) obj2;
        int iIntValue = num.intValue();
        int i2 = iIntValue & 6;
        pr9 pr9Var = pr9.q;
        if (i2 == 0) {
            i = (uu5Var.g(pr9Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= uu5Var.g(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= uu5Var.h(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= uu5Var.g(y93Var) ? 2048 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i |= uu5Var.i(vt5Var) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i |= uu5Var.i(et5Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i & 1, (599187 & i) != 599186)) {
            ca3.c(str, zBooleanValue, y93Var, pr9Var, vt5Var, et5Var, uu5Var, (i & 458752) | ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i));
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
