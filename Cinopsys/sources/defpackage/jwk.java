package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class jwk implements v8l {
    public final /* synthetic */ uyk a;

    public jwk(uyk uykVar) {
        this.a = uykVar;
    }

    @Override // defpackage.v8l
    public final void c(String str, String str2, Bundle bundle) {
        uyk uykVar = this.a;
        uykVar.c(new hyk(uykVar, str, str2, bundle, true));
    }

    @Override // defpackage.v8l
    public final String d() {
        fvk fvkVar = new fvk();
        uyk uykVar = this.a;
        uykVar.c(new mxk(uykVar, fvkVar, (byte) 3, false));
        return fvkVar.f(500L);
    }

    @Override // defpackage.v8l
    public final String e() {
        fvk fvkVar = new fvk();
        uyk uykVar = this.a;
        uykVar.c(new mxk(uykVar, fvkVar, (byte) 4, false));
        return fvkVar.f(500L);
    }

    @Override // defpackage.v8l
    public final void f(Bundle bundle) {
        uyk uykVar = this.a;
        uykVar.c(new bxk(uykVar, bundle));
    }

    @Override // defpackage.v8l
    public final void g(String str) {
        uyk uykVar = this.a;
        uykVar.c(new kxk(uykVar, str, (byte) 1));
    }

    @Override // defpackage.v8l
    public final void h(String str) {
        uyk uykVar = this.a;
        uykVar.c(new kxk(uykVar, str, (byte) 0));
    }

    @Override // defpackage.v8l
    public final long i() {
        return this.a.g();
    }

    @Override // defpackage.v8l
    public final void j(String str, String str2, Bundle bundle) {
        uyk uykVar = this.a;
        uykVar.c(new cxk(uykVar, str, str2, bundle));
    }

    @Override // defpackage.v8l
    public final List k(String str, String str2) {
        return this.a.f(str, str2);
    }

    @Override // defpackage.v8l
    public final int l(String str) {
        return this.a.b(str);
    }

    @Override // defpackage.v8l
    public final String m() {
        fvk fvkVar = new fvk();
        uyk uykVar = this.a;
        uykVar.c(new mxk(uykVar, fvkVar, (byte) 1));
        return fvkVar.f(50L);
    }

    @Override // defpackage.v8l
    public final String n() {
        fvk fvkVar = new fvk();
        uyk uykVar = this.a;
        uykVar.c(new mxk(uykVar, fvkVar, (byte) 0));
        return fvkVar.f(500L);
    }

    @Override // defpackage.v8l
    public final Map o(String str, String str2, boolean z) {
        return this.a.a(str, str2, z);
    }
}
