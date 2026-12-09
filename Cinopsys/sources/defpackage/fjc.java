package defpackage;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
public final class fjc {
    public final gi a;
    public final Boolean b = null;
    public final String c = null;
    public final rag d;
    public final blc e;
    public final Activity f;
    public final hqb g;

    public fjc(gi giVar) {
        this.a = giVar;
        this.d = (rag) giVar.d;
        this.e = (blc) giVar.b;
        this.f = (Activity) giVar.a;
        this.g = (hqb) giVar.c;
    }

    public final /* synthetic */ Activity a() {
        return this.f;
    }

    public final /* synthetic */ hqb b() {
        return this.g;
    }

    public final /* synthetic */ blc c() {
        return this.e;
    }

    public final Boolean d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fjc) && this.a == ((fjc) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PurchaseParams(builder=" + this.a + ')';
    }
}
