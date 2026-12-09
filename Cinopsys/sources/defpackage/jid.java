package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class jid extends lid {
    public final Map a;

    public jid(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jid) && this.a.equals(((jid) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ObjectValue(value=" + this.a + ')';
    }
}
