package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z0f implements j7j {
    public final p1f a;
    public final String b;

    public z0f(p1f p1fVar, String str) {
        p1fVar.getClass();
        str.getClass();
        this.a = p1fVar;
        this.b = str;
    }

    @Override // defpackage.j7j
    public final int a() {
        p1f p1fVar = this.a;
        int i = p1fVar.y - p1fVar.x;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    @Override // defpackage.j7j
    public final String b() {
        return null;
    }

    @Override // defpackage.j7j
    public final String c() {
        return this.b;
    }

    @Override // defpackage.j7j
    public final Double d() {
        return this.a.f;
    }

    @Override // defpackage.j7j
    public final String e() {
        p1f p1fVar = this.a;
        String str = p1fVar.k;
        return str == null ? p1fVar.w : str;
    }

    @Override // defpackage.j7j
    public final int f() {
        return this.a.j;
    }

    @Override // defpackage.j7j
    public final Integer g() {
        return this.a.g;
    }

    @Override // defpackage.j7j
    public final String h() {
        return null;
    }

    @Override // defpackage.j7j
    public final String i() {
        return this.a.i;
    }
}
