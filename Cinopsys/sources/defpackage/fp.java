package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class fp implements gq {
    public final String a;
    public final Map b;

    public fp(String str) {
        this.a = str;
        Map mapSingletonMap = Collections.singletonMap("screen_name", str);
        mapSingletonMap.getClass();
        this.b = mapSingletonMap;
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof fp) && this.a.equals(((fp) obj).a);
        }
        return true;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "screen_view";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ScreenView(screenName=", this.a, ")");
    }
}
