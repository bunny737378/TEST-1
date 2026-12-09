package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yr1 extends pua {
    public final byte[] a;
    public final o83 b;

    public yr1(byte[] bArr, o83 o83Var) {
        bArr.getClass();
        this.a = bArr;
        this.b = o83Var;
    }

    @Override // defpackage.qua
    public final Long a() {
        return Long.valueOf(this.a.length);
    }

    @Override // defpackage.qua
    public final o83 b() {
        return this.b;
    }

    @Override // defpackage.pua
    public final byte[] d() {
        return this.a;
    }
}
