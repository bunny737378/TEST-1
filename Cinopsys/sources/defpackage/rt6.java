package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface rt6 {
    static void a(rt6 rt6Var, int[] iArr, int i, int i2, int i3) {
        int i4 = (i3 & 2) != 0 ? 0 : i;
        int i5 = (i3 & 4) != 0 ? 0 : i2;
        int width = (i3 & 8) != 0 ? ((hv) rt6Var).a.getWidth() : 1;
        ((hv) rt6Var).c(iArr, i4, i5, width, (i3 & 16) != 0 ? ((hv) rt6Var).a.getHeight() : 1, width);
    }
}
