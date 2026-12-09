package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class uqb implements Parcelable {
    public static final Parcelable.Creator<uqb> CREATOR = new ekk((byte) 21);
    public final xbb q;
    public final d1d t;
    public final Integer u;
    public final sqb v;

    public uqb(xbb xbbVar, d1d d1dVar, Integer num, sqb sqbVar) {
        xbbVar.getClass();
        d1dVar.getClass();
        sqbVar.getClass();
        this.q = xbbVar;
        this.t = d1dVar;
        this.u = num;
        this.v = sqbVar;
    }

    public final gla a() {
        if (this.t != d1d.FINITE_RECURRING) {
            return null;
        }
        if (this.v.t == 0) {
            return gla.FREE_TRIAL;
        }
        Integer num = this.u;
        if (num != null && num.intValue() == 1) {
            return gla.SINGLE_PAYMENT;
        }
        if (num == null || num.intValue() <= 1) {
            return null;
        }
        return gla.DISCOUNTED_RECURRING_PAYMENT;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uqb)) {
            return false;
        }
        uqb uqbVar = (uqb) obj;
        return e77.i(this.q, uqbVar.q) && this.t == uqbVar.t && e77.i(this.u, uqbVar.u) && e77.i(this.v, uqbVar.v);
    }

    public final int hashCode() {
        int iHashCode = (this.t.hashCode() + (this.q.hashCode() * 31)) * 31;
        Integer num = this.u;
        return this.v.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "PricingPhase(billingPeriod=" + this.q + ", recurrenceMode=" + this.t + ", billingCycleCount=" + this.u + ", price=" + this.v + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        parcel.getClass();
        this.q.writeToParcel(parcel, i);
        parcel.writeString(this.t.name());
        Integer num = this.u;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        this.v.writeToParcel(parcel, i);
    }
}
