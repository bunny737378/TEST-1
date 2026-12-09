package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class lr4 {
    public final d35 a;
    public final fuf b;
    public final p32 c;
    public final wnd d;
    public final nxi e;
    public final boolean f;
    public final Map g;

    public /* synthetic */ lr4(d35 d35Var, fuf fufVar, p32 p32Var, wnd wndVar, nxi nxiVar, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : d35Var, (i & 2) != 0 ? null : fufVar, (i & 4) != 0 ? null : p32Var, (i & 8) != 0 ? null : wndVar, (i & 16) != 0 ? null : nxiVar, (i & 32) == 0, (i & 64) != 0 ? np4.q : linkedHashMap);
    }

    public final p32 a() {
        return this.c;
    }

    public final Map b() {
        return this.g;
    }

    public final d35 c() {
        return this.a;
    }

    public final boolean d() {
        return this.f;
    }

    public final wnd e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr4)) {
            return false;
        }
        lr4 lr4Var = (lr4) obj;
        return e77.i(this.a, lr4Var.a) && e77.i(this.b, lr4Var.b) && e77.i(this.c, lr4Var.c) && e77.i(this.d, lr4Var.d) && e77.i(this.e, lr4Var.e) && this.f == lr4Var.f && e77.i(this.g, lr4Var.g);
    }

    public final fuf f() {
        return this.b;
    }

    public final nxi g() {
        return this.e;
    }

    public final int hashCode() {
        d35 d35Var = this.a;
        int iHashCode = (d35Var != null ? d35Var.hashCode() : 0) * 31;
        fuf fufVar = this.b;
        int iHashCode2 = (iHashCode + (fufVar != null ? fufVar.hashCode() : 0)) * 31;
        p32 p32Var = this.c;
        int iHashCode3 = (iHashCode2 + (p32Var != null ? p32Var.hashCode() : 0)) * 31;
        wnd wndVar = this.d;
        int iHashCode4 = (iHashCode3 + (wndVar != null ? wndVar.hashCode() : 0)) * 31;
        nxi nxiVar = this.e;
        return this.g.hashCode() + tb2.d((iHashCode4 + (nxiVar != null ? nxiVar.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        return "EnterExitTransitionConfig(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=" + this.e + ", hold=" + this.f + ", effectsMap=" + this.g + ")";
    }

    public lr4(d35 d35Var, fuf fufVar, p32 p32Var, wnd wndVar, nxi nxiVar, boolean z, Map map) {
        this.a = d35Var;
        this.b = fufVar;
        this.c = p32Var;
        this.d = wndVar;
        this.e = nxiVar;
        this.f = z;
        this.g = map;
    }
}
