package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xba {
    public xba a = null;
    public xba b = null;
    public xba c = null;
    public xba d = null;
    public xba e = null;
    public ArrayList f = null;

    public void a(dm dmVar) {
        xba xbaVar = this.b;
        while (xbaVar != null) {
            xba xbaVar2 = xbaVar.e;
            xbaVar.a(dmVar);
            xbaVar = xbaVar2;
        }
    }

    public final void b(y1g y1gVar) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(y1gVar);
    }

    public final void c(xba xbaVar) {
        xbaVar.i();
        xbaVar.f(this);
        xba xbaVar2 = this.c;
        if (xbaVar2 == null) {
            this.b = xbaVar;
            this.c = xbaVar;
        } else {
            xbaVar2.e = xbaVar;
            xbaVar.d = xbaVar2;
            this.c = xbaVar;
        }
    }

    public final List d() {
        ArrayList arrayList = this.f;
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.EMPTY_LIST;
    }

    public final void e(xba xbaVar) {
        xbaVar.i();
        xba xbaVar2 = this.e;
        xbaVar.e = xbaVar2;
        if (xbaVar2 != null) {
            xbaVar2.d = xbaVar;
        }
        xbaVar.d = this;
        this.e = xbaVar;
        xba xbaVar3 = this.a;
        xbaVar.a = xbaVar3;
        if (xbaVar.e == null) {
            xbaVar3.c = xbaVar;
        }
    }

    public void f(xba xbaVar) {
        this.a = xbaVar;
    }

    public final void g(List list) {
        if (list.isEmpty()) {
            this.f = null;
        } else {
            this.f = new ArrayList(list);
        }
    }

    public String h() {
        return "";
    }

    public final void i() {
        xba xbaVar = this.d;
        if (xbaVar != null) {
            xbaVar.e = this.e;
        } else {
            xba xbaVar2 = this.a;
            if (xbaVar2 != null) {
                xbaVar2.b = this.e;
            }
        }
        xba xbaVar3 = this.e;
        if (xbaVar3 != null) {
            xbaVar3.d = xbaVar;
        } else {
            xba xbaVar4 = this.a;
            if (xbaVar4 != null) {
                xbaVar4.c = xbaVar;
            }
        }
        this.a = null;
        this.e = null;
        this.d = null;
    }

    public final String toString() {
        return cg5.n(getClass().getSimpleName(), "{", h(), "}");
    }
}
