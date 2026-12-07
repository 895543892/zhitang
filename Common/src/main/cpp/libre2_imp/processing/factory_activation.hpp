/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
#pragma once
#include "recovered_components.hpp"
#include <bit>
namespace libre2_processing {
struct FactoryActivation {
    std::int16_t activation_day{};
    std::uint16_t storage_days{};
    FactoryCoefficients coefficients{};
};
// Native 0x221ecc. This timestamp is Unix seconds, not the algorithm's
// separately stored 2010-epoch timestamp. The native code narrows the computed
// day to int16 before comparing it with the unsigned manufacturing day.
inline FactoryActivation derive_factory_activation(const FactoryMetadata& metadata,
        std::uint32_t unix_seconds,const std::array<std::int32_t,4>& profile){
    const int day=int(unix_seconds/86400u)-15706;
    FactoryActivation out{};
    out.activation_day=std::bit_cast<std::int16_t>(std::uint16_t(day));
    if(int(out.activation_day)>int(metadata.factory_day))
        out.storage_days=std::uint16_t(int(out.activation_day)-int(metadata.factory_day));
    out.coefficients=calculate_factory_coefficients(metadata.index,out.storage_days,metadata.correction_code,profile);
    return out;
}
inline FactoryActivation derive_factory_activation(const FactoryMetadata& metadata,
        std::uint32_t unix_seconds){
    return derive_factory_activation(metadata,unix_seconds,native_factory_parameters);
}
} // namespace libre2_processing
