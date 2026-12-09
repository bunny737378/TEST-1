package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qy3 extends pua {
    public final o83 a;
    public final long b;
    public final /* synthetic */ Object c;

    public qy3(o83 o83Var, Object obj) {
        this.c = obj;
        if (o83Var == null) {
            o83 o83Var2 = k83.a;
            o83Var = k83.b;
        }
        this.a = o83Var;
        this.b = ((byte[]) obj).length;
    }

    @Override // defpackage.qua
    public final Long a() {
        return Long.valueOf(this.b);
    }

    @Override // defpackage.qua
    public final o83 b() {
        return this.a;
    }

    @Override // defpackage.pua
    public final byte[] d() {
        return (byte[]) this.c;
    }
}
