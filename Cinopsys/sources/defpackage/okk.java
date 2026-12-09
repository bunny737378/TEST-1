package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class okk implements pkk {
    public static final mkk a = new mkk();

    public String a() {
        return "<unknown class>";
    }

    public String b() {
        return "<unknown method>";
    }

    public int c() {
        return 0;
    }

    public String d() {
        return null;
    }

    public String e() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogSite{ class=");
        sb.append(a());
        sb.append(", method=");
        sb.append(b());
        sb.append(", line=");
        sb.append(c());
        if (d() != null) {
            sb.append(", file=");
            sb.append(d());
        }
        if (e() != null) {
            sb.append(", filePath=");
            sb.append(e());
        }
        sb.append(" }");
        return sb.toString();
    }
}
