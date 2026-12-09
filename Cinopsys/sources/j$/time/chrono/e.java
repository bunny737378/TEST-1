package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements ChronoLocalDateTime, Temporal, j$.time.temporal.k, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    public final transient ChronoLocalDate a;
    public final transient LocalTime b;

    public e(ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        Objects.requireNonNull(localTime, "time");
        this.a = chronoLocalDate;
        this.b = localTime;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static e s(Chronology chronology, Temporal temporal) {
        e eVar = (e) temporal;
        if (chronology.equals(eVar.g())) {
            return eVar;
        }
        j$.time.h.e("Chronology mismatch, required: ", chronology.getId(), eVar.g().getId());
        return null;
    }

    private Object writeReplace() {
        return new b0((byte) 2, this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final e b(long j, TemporalUnit temporalUnit) {
        if (!(temporalUnit instanceof ChronoUnit)) {
            return s(this.a.g(), temporalUnit.B(this, j));
        }
        switch (d.a[((ChronoUnit) temporalUnit).ordinal()]) {
            case 1:
                return H(this.a, 0L, 0L, 0L, j);
            case 2:
                e eVarX = X(this.a.b(j / 86400000000L, (TemporalUnit) ChronoUnit.DAYS), this.b);
                return eVarX.H(eVarX.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                e eVarX2 = X(this.a.b(j / 86400000, (TemporalUnit) ChronoUnit.DAYS), this.b);
                return eVarX2.H(eVarX2.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return H(this.a, 0L, 0L, j, 0L);
            case 5:
                return H(this.a, 0L, j, 0L, 0L);
            case 6:
                return H(this.a, j, 0L, 0L, 0L);
            case 7:
                e eVarX3 = X(this.a.b(j / 256, (TemporalUnit) ChronoUnit.DAYS), this.b);
                return eVarX3.H(eVarX3.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return X(this.a.b(j, temporalUnit), this.b);
        }
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime G(ZoneId zoneId) {
        return i.B(zoneId, null, this);
    }

    public final e H(ChronoLocalDate chronoLocalDate, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        LocalTime localTime = this.b;
        if (j5 == 0) {
            return X(chronoLocalDate, localTime);
        }
        long j6 = j / 24;
        long jC0 = localTime.c0();
        long j7 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L) + jC0;
        long jFloorDiv = Math.floorDiv(j7, 86400000000000L) + j6 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
        long jFloorMod = Math.floorMod(j7, 86400000000000L);
        return X(chronoLocalDate.b(jFloorDiv, (TemporalUnit) ChronoUnit.DAYS), jFloorMod == jC0 ? this.b : LocalTime.O(jFloorMod));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final e a(long j, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return s(this.a.g(), temporalField.U(this, j));
        }
        boolean zY = ((ChronoField) temporalField).Y();
        ChronoLocalDate chronoLocalDate = this.a;
        return zY ? X(chronoLocalDate, this.b.a(j, temporalField)) : X(chronoLocalDate.a(j, temporalField), this.b);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final e l(LocalDate localDate) {
        return localDate != null ? X(localDate, this.b) : s(this.a.g(), (e) localDate.f(this));
    }

    public final e X(Temporal temporal, LocalTime localTime) {
        ChronoLocalDate chronoLocalDate = this.a;
        return (chronoLocalDate == temporal && this.b == localTime) ? this : new e(c.s(chronoLocalDate.g(), temporal), localTime);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && compareTo((ChronoLocalDateTime) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Y() ? this.b.h(temporalField) : this.a.h(temporalField);
        }
        return k(temporalField).a(j(temporalField), temporalField);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField != null && temporalField.s(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        return chronoField.isDateBased() || chronoField.Y();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Y() ? this.b.j(temporalField) : this.a.j(temporalField);
        }
        return temporalField.O(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.p k(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return (((ChronoField) temporalField).Y() ? this.b : this.a).k(temporalField);
        }
        return temporalField.B(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoLocalDate m() {
        return this.a;
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final LocalTime toLocalTime() {
        return this.b;
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    @Override // j$.time.temporal.Temporal
    public final long until(Temporal temporal, TemporalUnit temporalUnit) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDateTime chronoLocalDateTimeM = g().M(temporal);
        if (!(temporalUnit instanceof ChronoUnit)) {
            Objects.requireNonNull(temporalUnit, "unit");
            return temporalUnit.s(this, chronoLocalDateTimeM);
        }
        ChronoUnit chronoUnit = (ChronoUnit) temporalUnit;
        ChronoUnit chronoUnit2 = ChronoUnit.DAYS;
        if (chronoUnit.compareTo(chronoUnit2) >= 0) {
            ChronoLocalDate chronoLocalDateM = chronoLocalDateTimeM.m();
            if (chronoLocalDateTimeM.toLocalTime().compareTo(this.b) < 0) {
                chronoLocalDateM = chronoLocalDateM.d(1L, (TemporalUnit) chronoUnit2);
            }
            return this.a.until(chronoLocalDateM, temporalUnit);
        }
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        long j = chronoLocalDateTimeM.j(chronoField) - this.a.j(chronoField);
        switch (d.a[chronoUnit.ordinal()]) {
            case 1:
                j = Math.multiplyExact(j, 86400000000000L);
                break;
            case 2:
                j = Math.multiplyExact(j, 86400000000L);
                break;
            case 3:
                j = Math.multiplyExact(j, 86400000L);
                break;
            case 4:
                j = Math.multiplyExact(j, 86400L);
                break;
            case 5:
                j = Math.multiplyExact(j, 1440L);
                break;
            case 6:
                j = Math.multiplyExact(j, 24L);
                break;
            case 7:
                j = Math.multiplyExact(j, 2L);
                break;
        }
        return Math.addExact(j, this.b.until(chronoLocalDateTimeM.toLocalTime(), temporalUnit));
    }
}
