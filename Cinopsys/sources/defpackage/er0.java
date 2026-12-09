package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class er0 {
    public final HashSet a;

    public er0(HashSet hashSet) {
        this.a = hashSet;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof er0)) {
            return false;
        }
        return this.a.equals(((er0) obj).a);
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.a + "}";
    }
}
