package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t4h {
    public final b40 a;
    public final t5h b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final w04 g;
    public final eh7 h;
    public final fn5 i;
    public final pd8 j;
    public final long k;

    public t4h(b40 b40Var, t5h t5hVar, List list, int i, boolean z, int i2, w04 w04Var, eh7 eh7Var, fn5 fn5Var, pd8 pd8Var, long j) {
        this.a = b40Var;
        this.b = t5hVar;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = w04Var;
        this.h = eh7Var;
        this.i = fn5Var;
        this.j = pd8Var;
        this.k = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4h)) {
            return false;
        }
        t4h t4hVar = (t4h) obj;
        return e77.i(this.a, t4hVar.a) && e77.i(this.b, t4hVar.b) && e77.i(this.c, t4hVar.c) && this.d == t4hVar.d && this.e == t4hVar.e && this.f == t4hVar.f && e77.i(this.g, t4hVar.g) && this.h == t4hVar.h && e77.i(this.i, t4hVar.i) && e77.i(this.j, t4hVar.j) && g63.b(this.k, t4hVar.k);
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + bjb.f((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + bjb.b(this.f, tb2.d((bjb.f(bvc.g(this.b, this.a.hashCode() * 31, 31), 31, this.c) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31, 31, this.j.q);
    }

    public final String toString() {
        String strF = dtk.F(this.f);
        String strL = g63.l(this.k);
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", placeholders=");
        sb.append(this.c);
        sb.append(", maxLines=");
        sb.append(this.d);
        sb.append(", softWrap=");
        bjb.A(", overflow=", strF, ", density=", sb, this.e);
        sb.append(this.g);
        sb.append(", layoutDirection=");
        sb.append(this.h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.i);
        sb.append(", defaultLocaleList=");
        sb.append(this.j);
        sb.append(", constraints=");
        return tb2.q(sb, strL, ")");
    }
}
