package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eh3 extends sy1 {
    public final zm k;

    public eh3(zm zmVar) {
        this.k = zmVar;
    }

    @Override // defpackage.sy1
    public final Integer A(lib libVar) {
        return Integer.valueOf(libVar.f0(this.k.a));
    }

    @Override // defpackage.sy1
    public final int t(int i, int i2, eh7 eh7Var, lib libVar, int i3) {
        int iF0 = libVar.f0(this.k.a);
        if (iF0 == Integer.MIN_VALUE) {
            return 0;
        }
        int i4 = i3 - iF0;
        return eh7Var == eh7.t ? (i - i2) - i4 : i4;
    }
}
