package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public interface ChronoZonedDateTime<D extends ChronoLocalDate> extends Temporal, Comparable<ChronoZonedDateTime<?>> {
    ChronoZonedDateTime F(ZoneId zoneId);

    ZoneId J();

    default long W() {
        return ((m().toEpochDay() * 86400) + ((long) toLocalTime().toSecondOfDay())) - ((long) o().getTotalSeconds());
    }

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime a(long j, TemporalField temporalField);

    @Override // j$.time.temporal.Temporal
    ChronoZonedDateTime b(long j, TemporalUnit temporalUnit);

    @Override // j$.time.temporal.TemporalAccessor
    default Object e(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.e || temporalQuery == j$.time.temporal.n.a) {
            return J();
        }
        if (temporalQuery == j$.time.temporal.n.d) {
            return o();
        }
        if (temporalQuery == j$.time.temporal.n.g) {
            return toLocalTime();
        }
        if (temporalQuery == j$.time.temporal.n.b) {
            return g();
        }
        return temporalQuery == j$.time.temporal.n.c ? ChronoUnit.NANOS : temporalQuery.queryFrom(this);
    }

    default Chronology g() {
        return m().g();
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int h(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return super.h(temporalField);
        }
        int i = g.a[((ChronoField) temporalField).ordinal()];
        if (i != 1) {
            return i != 2 ? x().h(temporalField) : o().getTotalSeconds();
        }
        throw new j$.time.temporal.o("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.O(this);
        }
        int i = g.a[((ChronoField) temporalField).ordinal()];
        if (i != 1) {
            return i != 2 ? x().j(temporalField) : o().getTotalSeconds();
        }
        return W();
    }

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.p k(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return (temporalField == ChronoField.INSTANT_SECONDS || temporalField == ChronoField.OFFSET_SECONDS) ? ((ChronoField) temporalField).b : x().k(temporalField);
        }
        return temporalField.B(this);
    }

    @Override // j$.time.temporal.Temporal
    default ChronoZonedDateTime l(j$.time.temporal.k kVar) {
        return i.s(g(), kVar.f(this));
    }

    default ChronoLocalDate m() {
        return x().m();
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    default ChronoZonedDateTime d(long j, ChronoUnit chronoUnit) {
        return i.s(g(), super.d(j, chronoUnit));
    }

    ZoneOffset o();

    ChronoZonedDateTime p(ZoneId zoneId);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    default int compareTo(ChronoZonedDateTime chronoZonedDateTime) {
        int iCompare = Long.compare(W(), chronoZonedDateTime.W());
        return (iCompare == 0 && (iCompare = toLocalTime().d - chronoZonedDateTime.toLocalTime().d) == 0 && (iCompare = x().compareTo(chronoZonedDateTime.x())) == 0 && (iCompare = J().getId().compareTo(chronoZonedDateTime.J().getId())) == 0) ? g().compareTo(chronoZonedDateTime.g()) : iCompare;
    }

    default Instant toInstant() {
        return Instant.ofEpochSecond(W(), toLocalTime().d);
    }

    default LocalTime toLocalTime() {
        return x().toLocalTime();
    }

    ChronoLocalDateTime x();
}
