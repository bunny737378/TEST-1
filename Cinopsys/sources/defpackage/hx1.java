package defpackage;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;

/* JADX INFO: loaded from: classes.dex */
public abstract class hx1 implements xc7, Serializable, if7 {
    public transient xc7 q;
    public final Object t;
    public final Class u;
    public final String v;
    public final String w;
    public final boolean x;

    public hx1(Object obj, Class cls, String str, String str2, boolean z) {
        this.t = obj;
        this.u = cls;
        this.v = str;
        this.w = str2;
        this.x = z;
    }

    @Override // defpackage.if7
    public final GenericDeclaration a() {
        return zr4.G(e(), this.w);
    }

    public xc7 c() {
        r1d.a.getClass();
        return this;
    }

    public final hg2 e() {
        boolean z = this.x;
        Class cls = this.u;
        if (!z) {
            return r1d.a(cls);
        }
        r1d.a.getClass();
        return new g1b(cls);
    }
}
