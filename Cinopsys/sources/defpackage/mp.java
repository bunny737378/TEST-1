package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class mp implements gq {
    public final np a;
    public final Map b;

    public mp(np npVar) {
        this.a = npVar;
        Map mapSingletonMap = Collections.singletonMap("action", npVar.q);
        mapSingletonMap.getClass();
        this.b = mapSingletonMap;
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof mp) && this.a == ((mp) obj).a;
        }
        return true;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "social_action";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SocialAction(action=" + this.a + ")";
    }
}
