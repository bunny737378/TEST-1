package defpackage;

import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class meg {
    public final Map a;
    public final Date b;

    public meg(Map map, Date date) {
        this.a = map;
        this.b = date;
    }

    public final Date a() {
        return this.b;
    }

    public final Map b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof meg)) {
            return false;
        }
        meg megVar = (meg) obj;
        return this.a.equals(megVar.a) && this.b.equals(megVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SubscriberDimensions(values=" + this.a + ", asOf=" + this.b + ')';
    }
}
