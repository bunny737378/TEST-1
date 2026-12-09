package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ap implements gq {
    public final bp a;
    public final Map b;

    public ap(bp bpVar) {
        this.a = bpVar;
        Map mapSingletonMap = Collections.singletonMap("step", bpVar.q);
        mapSingletonMap.getClass();
        this.b = mapSingletonMap;
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ap) && this.a == ((ap) obj).a;
        }
        return true;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "onboarding";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Onboarding(step=" + this.a + ")";
    }
}
