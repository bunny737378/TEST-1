package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fq implements gq {
    public final String a;
    public final Map b;

    public fq(String str) {
        this.a = str;
        Map mapSingletonMap = Collections.singletonMap("announcement_id", str);
        mapSingletonMap.getClass();
        this.b = mapSingletonMap;
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fq) && this.a.equals(((fq) obj).a);
        }
        return true;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "whats_new_shown";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("WhatsNewShown(announcementId=", this.a, ")");
    }
}
