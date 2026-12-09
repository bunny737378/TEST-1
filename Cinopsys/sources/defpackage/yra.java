package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class yra {
    public final Context a;
    public final wsf b;
    public final vnd c;
    public final bpb d;
    public final mb5 e;
    public final ru1 f;
    public final ru1 g;
    public final ru1 h;
    public final x25 i;

    public yra(Context context, wsf wsfVar, vnd vndVar, bpb bpbVar, mb5 mb5Var, ru1 ru1Var, ru1 ru1Var2, ru1 ru1Var3, x25 x25Var) {
        this.a = context;
        this.b = wsfVar;
        this.c = vndVar;
        this.d = bpbVar;
        this.e = mb5Var;
        this.f = ru1Var;
        this.g = ru1Var2;
        this.h = ru1Var3;
        this.i = x25Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yra)) {
            return false;
        }
        yra yraVar = (yra) obj;
        return e77.i(this.a, yraVar.a) && e77.i(this.b, yraVar.b) && this.c == yraVar.c && this.d == yraVar.d && e77.i(this.e, yraVar.e) && this.f == yraVar.f && this.g == yraVar.g && this.h == yraVar.h && this.i.equals(yraVar.i);
    }

    public final int hashCode() {
        return this.i.a.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 961)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.a + ", size=" + this.b + ", scale=" + this.c + ", precision=" + this.d + ", diskCacheKey=null, fileSystem=" + this.e + ", memoryCachePolicy=" + this.f + ", diskCachePolicy=" + this.g + ", networkCachePolicy=" + this.h + ", extras=" + this.i + ")";
    }
}
