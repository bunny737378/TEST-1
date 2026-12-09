package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x3g implements id5 {
    public final float a;
    public final float b;
    public final Object c;

    public /* synthetic */ x3g(int i, Object obj) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }

    @Override // defpackage.b30
    public final dxi a(zji zjiVar) {
        Object obj = this.c;
        return new mxi(this.a, this.b, obj == null ? null : (j30) zjiVar.a.j(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x3g) {
            x3g x3gVar = (x3g) obj;
            if (x3gVar.a == this.a && x3gVar.b == this.b && e77.i(x3gVar.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + fk2.b(this.a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public x3g(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }
}
