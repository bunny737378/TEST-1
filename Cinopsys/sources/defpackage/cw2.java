package defpackage;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class cw2 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public vw2 f;
    public final HashSet g;

    public cw2(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(plc.a(cls));
        for (Class cls2 : clsArr) {
            qt.h("Null interface", cls2);
            this.b.add(plc.a(cls2));
        }
    }

    public final void a(b14 b14Var) {
        if (this.b.contains(b14Var.a)) {
            ds.i("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(b14Var);
        }
    }

    public final dw2 b() {
        if (!(this.f != null)) {
            ds.r("Missing required property: factory.");
            return null;
        }
        return new dw2(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    public final void c() {
        if (this.d == 0) {
            this.d = (byte) 2;
        } else {
            ds.r("Instantiation type has already been set.");
        }
    }

    public cw2(plc plcVar, plc... plcVarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(plcVar);
        for (plc plcVar2 : plcVarArr) {
            qt.h("Null interface", plcVar2);
        }
        Collections.addAll(this.b, plcVarArr);
    }
}
