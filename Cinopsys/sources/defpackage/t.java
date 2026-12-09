package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class t implements dd0 {
    public final Object q;
    public Object t;
    public final Serializable u;

    public t(Object obj) {
        this.q = obj;
        this.u = new ArrayList();
        this.t = obj;
    }

    @Override // defpackage.dd0
    public final void b(Object obj) {
        ((ArrayList) this.u).add(this.t);
        this.t = obj;
    }

    public final void c() {
        ((ArrayList) this.u).clear();
        this.t = this.q;
        k();
    }

    public boolean d() {
        return false;
    }

    public abstract String f(boolean z);

    public boolean j() {
        return false;
    }

    public void k() {
        Object obj = this.q;
        obj.getClass();
        ((bo4) obj).c.clear();
    }

    @Override // defpackage.dd0
    public final void p() {
        this.t = bki.R((ArrayList) this.u);
    }

    @Override // defpackage.dd0
    public final Object y() {
        return this.t;
    }

    public t(String str, String str2, String str3) {
        this.q = str;
        this.t = str2;
        this.u = str3;
    }
}
