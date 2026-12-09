package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aq0 extends qf3 {
    public final List a;

    public aq0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qf3)) {
            return false;
        }
        return this.a.equals(((aq0) ((qf3) obj)).a);
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return ee6.i("}", new StringBuilder("RolloutsState{rolloutAssignments="), this.a);
    }
}
