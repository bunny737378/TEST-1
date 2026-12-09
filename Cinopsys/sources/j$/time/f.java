package j$.time;

import defpackage.jaa;
import j$.time.chrono.Chronology;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalQuery;
import j$.time.temporal.TemporalUnit;

/* JADX INFO: compiled from: r8-map-id-46bc6fe1e2735a28e8252689524a6edbbdca3d98bc1e3eff23de6a6ca0fecdb7 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements TemporalQuery, j$.time.temporal.k {
    public final /* synthetic */ byte a;

    public /* synthetic */ f(byte b) {
        this.a = b;
    }

    @Override // j$.time.temporal.k
    public final Temporal f(Temporal temporal) {
        ChronoField chronoField = ChronoField.DAY_OF_MONTH;
        return temporal.a(temporal.k(chronoField).d, chronoField);
    }

    @Override // j$.time.temporal.TemporalQuery
    public final Object queryFrom(TemporalAccessor temporalAccessor) {
        byte b = this.a;
        f fVar = j$.time.temporal.n.a;
        switch (b) {
            case 0:
                return LocalDate.H(temporalAccessor);
            case 1:
                return LocalDateTime.B(temporalAccessor);
            case 2:
                return LocalTime.B(temporalAccessor);
            case 3:
                return YearMonth.s(temporalAccessor);
            case 4:
                return ZonedDateTime.B(temporalAccessor);
            case 5:
                f fVar2 = DateTimeFormatterBuilder.h;
                ZoneId zoneId = (ZoneId) temporalAccessor.e(fVar);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 6:
            default:
                ChronoField chronoField = ChronoField.NANO_OF_DAY;
                if (temporalAccessor.i(chronoField)) {
                    return LocalTime.O(temporalAccessor.j(chronoField));
                }
                return null;
            case 7:
                return (ZoneId) temporalAccessor.e(fVar);
            case 8:
                return (Chronology) temporalAccessor.e(j$.time.temporal.n.b);
            case 9:
                return (TemporalUnit) temporalAccessor.e(j$.time.temporal.n.c);
            case 10:
                ChronoField chronoField2 = ChronoField.OFFSET_SECONDS;
                if (temporalAccessor.i(chronoField2)) {
                    return ZoneOffset.ofTotalSeconds(temporalAccessor.h(chronoField2));
                }
                return null;
            case 11:
                ZoneId zoneId2 = (ZoneId) temporalAccessor.e(fVar);
                return zoneId2 == null ? (ZoneId) temporalAccessor.e(j$.time.temporal.n.d) : zoneId2;
            case 12:
                ChronoField chronoField3 = ChronoField.EPOCH_DAY;
                if (temporalAccessor.i(chronoField3)) {
                    return LocalDate.ofEpochDay(temporalAccessor.j(chronoField3));
                }
                return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return "ZoneId";
            case 8:
                return "Chronology";
            case 9:
                return "Precision";
            case 10:
                return "ZoneOffset";
            case 11:
                return "Zone";
            case 12:
                return "LocalDate";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
