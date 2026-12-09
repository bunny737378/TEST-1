package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zcl {
    public final rcl a;
    public final oel b;

    public zcl(rcl rclVar, oel oelVar) {
        this.a = rclVar;
        this.b = oelVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zcl) {
            zcl zclVar = (zcl) obj;
            rcl rclVar = zclVar.a;
            rcl rclVar2 = this.a;
            if (rclVar2 != null ? rclVar2 == rclVar : rclVar == null) {
                return this.b == zclVar.b;
            }
        }
        return false;
    }

    public final int hashCode() {
        rcl rclVar = this.a;
        return (((rclVar == null ? 0 : rclVar.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String string = this.b.toString();
        StringBuilder sb = new StringBuilder(strValueOf.length() + 52 + string.length() + 1);
        tb2.A(sb, "SnapshotBlobAndResult{snapshotBlob=", strValueOf, ", snapshotResult=", string);
        sb.append('}');
        return sb.toString();
    }
}
