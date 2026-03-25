//package com.surelock.surelockapplication.accountsmicroservice.response;
//
//import ch.qos.logback.core.model.ComponentModel;
//import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
//import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
//import org.apache.catalina.mapper.Mapper;
//import org.springframework.web.bind.annotation.Mapping;
//import sun.font.CompositeFont;
//import tools.jackson.databind.cfg.MapperBuilderState;
//
//@Mapper(ComponentModel = "Spring")
//public interface AccountMapper {
//
//    AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);
//
//    @Mapping(source = "Balance", target = "openingBalance")
//    AccountResponse toResponse(Account account);
//
//    @Mapping()
//    Account toEntity (OpenAccountRequest request);
//}
