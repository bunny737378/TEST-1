package j$.time.chrono;

import defpackage.jaa;
import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends c {
    private static final long serialVersionUID = -5207853542612002020L;
    public final transient l a;
    public final transient int b;
    public final transient int c;
    public final transient int d;

    public n(l lVar, long j) {
        int i = (int) j;
        lVar.a0();
        if (i < lVar.f || i >= lVar.g) {
            j$.time.h.a("Hijrah date out of range");
            throw null;
        }
        int iBinarySearch = Arrays.binarySearch(lVar.e, i);
        iBinarySearch = iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
        int[] iArr = {lVar.c0(iBinarySearch), ((lVar.h + iBinarySearch) % 12) + 1, (i - lVar.e[iBinarySearch]) + 1};
        this.a = lVar;
        this.b = iArr[0];
        this.c = iArr[1];
        this.d = iArr[2];
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new b0((byte) 6, this);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime K(LocalTime localTime) {
        return new e(this, localTime);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j N() {
        return o.AH;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate Q(j$.time.temporal.m mVar) {
        return (n) super.Q(mVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int T() {
        return this.a.g0(this.b, 12);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate U(long j) {
        return j == 0 ? this : a0(Math.addExact(this.b, (int) j), this.c, this.d);
    }

    public final int X() {
        return this.a.g0(this.b, this.c - 1) + this.d;
    }

    @Override // j$.time.chrono.c
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final n H(long j) {
        return new n(this.a, toEpochDay() + j);
    }

    @Override // j$.time.chrono.c
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final n O(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.b) * 12) + ((long) (this.c - 1)) + j;
        l lVar = this.a;
        long jFloorDiv = Math.floorDiv(j2, 12L);
        if (jFloorDiv >= lVar.c0(0) && jFloorDiv <= lVar.c0(lVar.e.length - 1) - 1) {
            return a0((int) jFloorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.d);
        }
        throw new DateTimeException("Invalid Hijrah year: " + jFloorDiv);
    }

    public final n a0(int i, int i2, int i3) {
        int iE0 = this.a.e0(i, i2);
        if (i3 > iE0) {
            i3 = iE0;
        }
        return new n(this.a, i, i2, i3);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j, TemporalUnit temporalUnit) {
        return (n) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final n a(long j, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (n) super.a(j, temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        this.a.z(chronoField).b(j, chronoField);
        int i = (int) j;
        switch (m.a[chronoField.ordinal()]) {
            case 1:
                return a0(this.b, this.c, i);
            case 2:
                return H(Math.min(i, T()) - X());
            case 3:
                return H((j - j(ChronoField.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return H(j - ((long) (((int) Math.floorMod(toEpochDay() + 3, 7L)) + 1)));
            case 5:
                return H(j - j(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return H(j - j(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new n(this.a, j);
            case 8:
                return H((j - j(ChronoField.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return a0(this.b, i, this.d);
            case 10:
                return O(j - (((((long) this.b) * 12) + ((long) this.c)) - 1));
            case 11:
                if (this.b < 1) {
                    i = 1 - i;
                }
                return a0(i, this.c, this.d);
            case 12:
                return a0(i, this.c, this.d);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return a0(1 - this.b, this.c, this.d);
            default:
                throw new j$.time.temporal.o(j$.time.c.a("Unsupported field: ", temporalField));
        }
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c */
    public final Temporal l(LocalDate localDate) {
        return (n) super.l(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate d(long j, TemporalUnit temporalUnit) {
        return (n) super.d(j, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.b == nVar.b && this.c == nVar.c && this.d == nVar.d && this.a.equals(nVar.a)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final Chronology g() {
        return this.a;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        this.a.getClass();
        return (2100100019 ^ (i & (-2048))) ^ (((i << 11) + (i2 << 6)) + i3);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        int iX;
        int iFloorMod;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.O(this);
        }
        switch (m.a[((ChronoField) temporalField).ordinal()]) {
            case 1:
                iX = this.d;
                return iX;
            case 2:
                iX = X();
                return iX;
            case 3:
                iFloorMod = (this.d - 1) / 7;
                iX = iFloorMod + 1;
                return iX;
            case 4:
                iFloorMod = (int) Math.floorMod(toEpochDay() + 3, 7L);
                iX = iFloorMod + 1;
                return iX;
            case 5:
                iFloorMod = (this.d - 1) % 7;
                iX = iFloorMod + 1;
                return iX;
            case 6:
                iFloorMod = (X() - 1) % 7;
                iX = iFloorMod + 1;
                return iX;
            case 7:
                return toEpochDay();
            case 8:
                iFloorMod = (X() - 1) / 7;
                iX = iFloorMod + 1;
                return iX;
            case 9:
                iX = this.c;
                return iX;
            case 10:
                return ((((long) this.b) * 12) + ((long) this.c)) - 1;
            case 11:
                iX = this.b;
                return iX;
            case 12:
                iX = this.b;
                return iX;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return this.b <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.o(j$.time.c.a("Unsupported field: ", temporalField));
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.p k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.B(this);
        }
        if (!i(temporalField)) {
            throw new j$.time.temporal.o(j$.time.c.a("Unsupported field: ", temporalField));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i = m.a[chronoField.ordinal()];
        if (i == 1) {
            return j$.time.temporal.p.f(1L, this.a.e0(this.b, this.c));
        }
        if (i != 2) {
            return i != 3 ? this.a.z(chronoField) : j$.time.temporal.p.f(1L, 5L);
        }
        return j$.time.temporal.p.f(1L, T());
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate l(j$.time.temporal.k kVar) {
        return (n) super.l(kVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.a.d0(this.b, this.c, this.d);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean y() {
        return this.a.V(this.b);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j, TemporalUnit temporalUnit) {
        return (n) super.b(j, temporalUnit);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal d(long j, TemporalUnit temporalUnit) {
        return (n) super.d(j, temporalUnit);
    }

    public n(l lVar, int i, int i2, int i3) {
        lVar.d0(i, i2, i3);
        this.a = lVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
