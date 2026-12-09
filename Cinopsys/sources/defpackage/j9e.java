package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j9e implements i9e, bv1 {
    public final i9e a;
    public final String b;
    public final Set c;

    public j9e(i9e i9eVar) {
        i9eVar.getClass();
        this.a = i9eVar;
        this.b = i9eVar.a() + '?';
        this.c = zsk.k(i9eVar);
    }

    @Override // defpackage.i9e
    public final String a() {
        return this.b;
    }

    @Override // defpackage.bv1
    public final Set b() {
        return this.c;
    }

    @Override // defpackage.i9e
    public final boolean c() {
        return true;
    }

    @Override // defpackage.i9e
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // defpackage.i9e
    public final dtk e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j9e) {
            return e77.i(this.a, ((j9e) obj).a);
        }
        return false;
    }

    @Override // defpackage.i9e
    public final int f() {
        return this.a.f();
    }

    @Override // defpackage.i9e
    public final String g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.i9e
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.i9e
    public final boolean h() {
        return this.a.h();
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.i9e
    public final List i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.i9e
    public final i9e j(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.i9e
    public final boolean k(int i) {
        return this.a.k(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
