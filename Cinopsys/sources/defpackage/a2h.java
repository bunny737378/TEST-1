package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a2h extends y5g {
    public r0h c;
    public List d;
    public h5h e;
    public t5h f;
    public boolean g;
    public boolean h;
    public float i;
    public float j;
    public eh7 k;
    public fn5 l;
    public pd8 m;
    public long n;
    public u4h o;

    public a2h() {
        super(xyf.h().g());
        this.i = Float.NaN;
        this.j = Float.NaN;
        this.n = h63.b(0, 0, 0, 0, 15);
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        a2h a2hVar = (a2h) y5gVar;
        this.c = a2hVar.c;
        this.d = a2hVar.d;
        this.e = a2hVar.e;
        this.f = a2hVar.f;
        this.g = a2hVar.g;
        this.h = a2hVar.h;
        this.i = a2hVar.i;
        this.j = a2hVar.j;
        this.k = a2hVar.k;
        this.l = a2hVar.l;
        this.m = a2hVar.m;
        this.n = a2hVar.n;
        this.o = a2hVar.o;
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return new a2h();
    }

    public final String toString() {
        r0h r0hVar = this.c;
        List list = this.d;
        h5h h5hVar = this.e;
        t5h t5hVar = this.f;
        boolean z = this.g;
        boolean z2 = this.h;
        float f = this.i;
        float f2 = this.j;
        eh7 eh7Var = this.k;
        fn5 fn5Var = this.l;
        pd8 pd8Var = this.m;
        String strL = g63.l(this.n);
        u4h u4hVar = this.o;
        StringBuilder sb = new StringBuilder("CacheRecord(visualText=");
        sb.append((Object) r0hVar);
        sb.append(", annotations=");
        sb.append(list);
        sb.append(", composition=");
        sb.append(h5hVar);
        sb.append(", textStyle=");
        sb.append(t5hVar);
        sb.append(", singleLine=");
        ee6.t(sb, z, ", softWrap=", z2, ", densityValue=");
        tb2.z(sb, f, ", fontScale=", f2, ", layoutDirection=");
        sb.append(eh7Var);
        sb.append(", fontFamilyResolver=");
        sb.append(fn5Var);
        sb.append(", defaultLocaleList=");
        sb.append(pd8Var);
        sb.append(", constraints=");
        sb.append(strL);
        sb.append(", layoutResult=");
        sb.append(u4hVar);
        sb.append(")");
        return sb.toString();
    }
}
