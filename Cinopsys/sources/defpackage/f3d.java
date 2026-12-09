package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f3d {
    public final String a;
    public g3d b;
    public long c;
    public final List d;

    public f3d(String str, g3d g3dVar, long j) {
        ArrayList arrayList = new ArrayList();
        str.getClass();
        g3dVar.getClass();
        this.a = str;
        this.b = g3dVar;
        this.c = j;
        this.d = arrayList;
    }

    public final List a() {
        return this.d;
    }

    public final g3d b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.c;
    }

    public final void e(g3d g3dVar) {
        g3dVar.getClass();
        this.b = g3dVar;
    }

    public final void f(long j) {
        this.c = j;
    }
}
