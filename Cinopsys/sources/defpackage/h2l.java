package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h2l {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final /* synthetic */ k2l d;

    /* JADX WARN: Multi-variable type inference failed */
    public h2l(k2l k2lVar, int i, boolean z, boolean z2) {
        this.d = k2lVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final void a(String str) {
        this.d.e0(this.a, this.b, this.c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.d.e0(this.a, this.b, this.c, str, obj, null, null);
    }

    public final void c(Object obj, Object obj2, String str) {
        this.d.e0(this.a, this.b, this.c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.d.e0(this.a, this.b, this.c, str, obj, obj2, obj3);
    }
}
