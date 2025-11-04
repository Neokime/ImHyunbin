package com.four.animory.controller.admin;

import com.four.animory.dto.common.PageRequestDTO;
import com.four.animory.dto.common.PageResponseDTO;
import com.four.animory.dto.notice.NoticeBoardDTO;
import com.four.animory.service.notice.NoticeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/notice")
@Log4j2
public class AdminNoticeController {

    @Autowired
    NoticeService noticeService;


    @GetMapping("/register")
    public void registerGet() {
        log.info("registerGet");
    }


    @PostMapping("/register")
    public String registerPost(NoticeBoardDTO noticeBoardDTO) {
        log.info("registerPost {}", noticeBoardDTO);
        Long bno = noticeService.insertNotice(noticeBoardDTO);
        log.info("noticeBoard insert success: bno={}", bno);
        return "redirect:/admin/notice/list";
    }


    @GetMapping("/list")
    public void list(PageRequestDTO pageRequestDTO, Model model) {
        PageResponseDTO<NoticeBoardDTO> responseDTO = noticeService.getList(pageRequestDTO);
        model.addAttribute("responseDTO", responseDTO);
        model.addAttribute("pageRequestDTO", pageRequestDTO);
    }


    @GetMapping({"view", "modify"})
    public void readNotice(Long bno, PageRequestDTO pageRequestDTO, Model model) {
        log.info("view/modify bno={}", bno);
        NoticeBoardDTO dto = noticeService.getNotice(bno);
        model.addAttribute("notice", dto);
        model.addAttribute("pageRequestDTO", pageRequestDTO);
    }


    @PostMapping("/modify")
    public String modifyPost(NoticeBoardDTO noticeBoardDTO,
                             PageRequestDTO pageRequestDTO,
                             RedirectAttributes rttr) {
        log.info("modifyPost {}", noticeBoardDTO);
        noticeService.updateNotice(noticeBoardDTO);

        rttr.addAttribute("bno", noticeBoardDTO.getBno());
        return "redirect:/admin/notice/view";
    }


    @PostMapping("/remove")
    public String removePost(Long bno) {
        log.info("removePost bno={}", bno);
        noticeService.removeNotice(bno);
        return "redirect:/admin/notice/list";
    }
}
