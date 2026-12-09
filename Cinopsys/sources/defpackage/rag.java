package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class rag implements l9d {
    public static final Parcelable.Creator<rag> CREATOR = new ekk((byte) 22);
    public static final rag t;
    public static final rag u;
    public static final rag v;
    public static final rag w;
    public static final rag x;
    public static final List y;
    public final String q;

    static {
        rag ragVar = new rag("WITHOUT_PRORATION");
        t = ragVar;
        rag ragVar2 = new rag("WITH_TIME_PRORATION");
        u = ragVar2;
        rag ragVar3 = new rag("CHARGE_FULL_PRICE");
        v = ragVar3;
        rag ragVar4 = new rag("CHARGE_PRORATED_PRICE");
        w = ragVar4;
        rag ragVar5 = new rag("DEFERRED");
        x = ragVar5;
        y = bn1.O(ragVar, ragVar2, ragVar3, ragVar4, ragVar5);
    }

    public rag(String str) {
        str.getClass();
        this.q = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rag) && e77.i(this.q, ((rag) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.q);
    }
}
